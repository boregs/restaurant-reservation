-- ===========================================================================
-- SECOND DRAFT of the database schema. Not final and not a Flyway migration:
-- nothing runs this file automatically.
--
-- Based on docs/database.md. Requires PostgreSQL 16+. Run on an empty database.
-- ===========================================================================

-- Table booking platform: PostgreSQL 16+

-- ---------------------------------------------------------------------------
-- Extensions and shared functions
-- ---------------------------------------------------------------------------
CREATE EXTENSION IF NOT EXISTS citext;
CREATE EXTENSION IF NOT EXISTS btree_gist;

CREATE FUNCTION set_updated_at() RETURNS trigger
LANGUAGE plpgsql AS $$
BEGIN
    NEW.updated_at := now();
    RETURN NEW;
END;
$$;

-- ---------------------------------------------------------------------------
-- Staff accounts (created first: other tables reference users)
-- ---------------------------------------------------------------------------
CREATE TABLE users (
    id                 BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    uuid               UUID         NOT NULL DEFAULT gen_random_uuid() UNIQUE,
    email              CITEXT       NOT NULL UNIQUE,
    password_hash      VARCHAR(255),
    first_name         VARCHAR(100) NOT NULL,
    last_name          VARCHAR(100) NOT NULL,
    is_platform_admin  BOOLEAN      NOT NULL DEFAULT FALSE,
    active             BOOLEAN      NOT NULL DEFAULT TRUE,
    failed_login_count SMALLINT     NOT NULL DEFAULT 0,
    locked_until       TIMESTAMPTZ,
    last_login_at      TIMESTAMPTZ,
    created_at         TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at         TIMESTAMPTZ  NOT NULL DEFAULT now(),
    version            INTEGER      NOT NULL DEFAULT 0
);

-- ---------------------------------------------------------------------------
-- Restaurants and configuration
-- ---------------------------------------------------------------------------
CREATE TABLE restaurants (
    id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    uuid         UUID         NOT NULL DEFAULT gen_random_uuid() UNIQUE,
    slug         VARCHAR(80)  NOT NULL UNIQUE
                 CHECK (slug ~ '^[a-z0-9]+(-[a-z0-9]+)*$'),
    name         VARCHAR(150) NOT NULL,
    time_zone    VARCHAR(64)  NOT NULL DEFAULT 'America/Sao_Paulo',
    phone        VARCHAR(20),
    email        CITEXT,
    address_line VARCHAR(200),
    city         VARCHAR(100),
    state        VARCHAR(2),
    postal_code  VARCHAR(10),
    active       BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at   TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at   TIMESTAMPTZ  NOT NULL DEFAULT now(),
    version      INTEGER      NOT NULL DEFAULT 0
);

CREATE TABLE restaurant_settings (
    restaurant_id                    BIGINT  PRIMARY KEY
                                     REFERENCES restaurants (id) ON DELETE RESTRICT,
    booking_duration_minutes         INTEGER NOT NULL DEFAULT 120  CHECK (booking_duration_minutes > 0),
    slot_interval_minutes            INTEGER NOT NULL DEFAULT 30   CHECK (slot_interval_minutes > 0 AND 1440 % slot_interval_minutes = 0),
    turnover_buffer_minutes          INTEGER NOT NULL DEFAULT 15   CHECK (turnover_buffer_minutes >= 0),
    min_lead_time_minutes            INTEGER NOT NULL DEFAULT 1440 CHECK (min_lead_time_minutes >= 0),
    max_advance_days                 INTEGER NOT NULL DEFAULT 60   CHECK (max_advance_days > 0),
    max_party_size                   INTEGER NOT NULL DEFAULT 12   CHECK (max_party_size > 0),
    max_active_bookings_per_customer INTEGER NOT NULL DEFAULT 3    CHECK (max_active_bookings_per_customer > 0),
    hold_minutes                     INTEGER NOT NULL DEFAULT 15   CHECK (hold_minutes > 0),
    reminder_lead_minutes            INTEGER NOT NULL DEFAULT 2880,
    confirmation_deadline_minutes    INTEGER NOT NULL DEFAULT 720  CHECK (confirmation_deadline_minutes >= 0),
    no_show_grace_minutes            INTEGER NOT NULL DEFAULT 15   CHECK (no_show_grace_minutes >= 0),
    check_in_early_minutes           INTEGER NOT NULL DEFAULT 60   CHECK (check_in_early_minutes >= 0),
    updated_at                       TIMESTAMPTZ NOT NULL DEFAULT now(),
    version                          INTEGER NOT NULL DEFAULT 0,
    CONSTRAINT restaurant_settings_reminder_before_deadline
        CHECK (reminder_lead_minutes > confirmation_deadline_minutes),
    CONSTRAINT restaurant_settings_deadline_within_lead_time
        CHECK (confirmation_deadline_minutes < min_lead_time_minutes)
);

CREATE TABLE opening_hours (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    restaurant_id BIGINT   NOT NULL REFERENCES restaurants (id) ON DELETE RESTRICT,
    day_of_week   SMALLINT NOT NULL CHECK (day_of_week BETWEEN 1 AND 7), -- ISO, 1 = Monday
    opens_at      TIME     NOT NULL,
    closes_at     TIME     NOT NULL -- closes_at <= opens_at: ends the next day (BR-04)
);

CREATE TABLE closures (
    id                 BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    uuid               UUID        NOT NULL DEFAULT gen_random_uuid() UNIQUE,
    restaurant_id      BIGINT      NOT NULL REFERENCES restaurants (id) ON DELETE RESTRICT,
    starts_at          TIMESTAMPTZ NOT NULL,
    ends_at            TIMESTAMPTZ NOT NULL,
    reason             VARCHAR(200),
    created_by_user_id BIGINT      NOT NULL REFERENCES users (id) ON DELETE RESTRICT,
    created_at         TIMESTAMPTZ NOT NULL DEFAULT now(),
    CHECK (ends_at > starts_at)
);

-- ---------------------------------------------------------------------------
-- Floor plan
-- ---------------------------------------------------------------------------
CREATE TABLE dining_areas (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    uuid          UUID        NOT NULL DEFAULT gen_random_uuid() UNIQUE,
    restaurant_id BIGINT      NOT NULL REFERENCES restaurants (id) ON DELETE RESTRICT,
    name          VARCHAR(60) NOT NULL,
    is_outdoor    BOOLEAN     NOT NULL DEFAULT FALSE,
    sort_order    INTEGER     NOT NULL DEFAULT 0,
    created_at    TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at    TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (id, restaurant_id),
    UNIQUE (restaurant_id, name)
);

CREATE TABLE restaurant_tables (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    uuid           UUID        NOT NULL DEFAULT gen_random_uuid() UNIQUE,
    restaurant_id  BIGINT      NOT NULL REFERENCES restaurants (id) ON DELETE RESTRICT,
    area_id        BIGINT      NOT NULL,
    label          VARCHAR(20) NOT NULL,
    seats          INTEGER     NOT NULL CHECK (seats > 0),
    min_party_size INTEGER     NOT NULL DEFAULT 1,
    shape          VARCHAR(20) NOT NULL DEFAULT 'SQUARE'
                   CHECK (shape IN ('ROUND', 'SQUARE', 'RECTANGLE')),
    pos_x          INTEGER     NOT NULL CHECK (pos_x >= 0),
    pos_y          INTEGER     NOT NULL CHECK (pos_y >= 0),
    width          INTEGER     NOT NULL CHECK (width > 0),
    height         INTEGER     NOT NULL CHECK (height > 0),
    rotation       SMALLINT    NOT NULL DEFAULT 0 CHECK (rotation BETWEEN 0 AND 359),
    active         BOOLEAN     NOT NULL DEFAULT TRUE,
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    version        INTEGER     NOT NULL DEFAULT 0,
    UNIQUE (id, restaurant_id),
    UNIQUE (restaurant_id, label),
    CHECK (min_party_size BETWEEN 1 AND seats),
    FOREIGN KEY (area_id, restaurant_id)
        REFERENCES dining_areas (id, restaurant_id) ON DELETE RESTRICT
);

CREATE TABLE table_combinations (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    uuid           UUID        NOT NULL DEFAULT gen_random_uuid() UNIQUE,
    restaurant_id  BIGINT      NOT NULL REFERENCES restaurants (id) ON DELETE RESTRICT,
    name           VARCHAR(60) NOT NULL,
    seats          INTEGER     NOT NULL CHECK (seats > 0),
    min_party_size INTEGER     NOT NULL DEFAULT 1,
    active         BOOLEAN     NOT NULL DEFAULT TRUE,
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    version        INTEGER     NOT NULL DEFAULT 0,
    UNIQUE (id, restaurant_id),
    UNIQUE (restaurant_id, name),
    CHECK (min_party_size BETWEEN 1 AND seats)
);

CREATE TABLE table_combination_members (
    combination_id BIGINT NOT NULL,
    table_id       BIGINT NOT NULL,
    restaurant_id  BIGINT NOT NULL,
    PRIMARY KEY (combination_id, table_id),
    FOREIGN KEY (combination_id, restaurant_id)
        REFERENCES table_combinations (id, restaurant_id) ON DELETE CASCADE,
    FOREIGN KEY (table_id, restaurant_id)
        REFERENCES restaurant_tables (id, restaurant_id) ON DELETE RESTRICT
);

-- ---------------------------------------------------------------------------
-- Customers and bookings
-- ---------------------------------------------------------------------------
CREATE TABLE customers (
    id                BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    uuid              UUID         NOT NULL DEFAULT gen_random_uuid() UNIQUE,
    email             CITEXT       UNIQUE,
    first_name        VARCHAR(100) NOT NULL,
    last_name         VARCHAR(100) NOT NULL,
    phone             VARCHAR(20),
    email_verified_at TIMESTAMPTZ,
    last_booking_at   TIMESTAMPTZ,
    anonymized_at     TIMESTAMPTZ,
    created_at        TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at        TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE TABLE bookings (
    id                 BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    uuid               UUID         NOT NULL DEFAULT gen_random_uuid() UNIQUE,
    restaurant_id      BIGINT       NOT NULL REFERENCES restaurants (id) ON DELETE RESTRICT,
    customer_id        BIGINT       NOT NULL REFERENCES customers (id) ON DELETE RESTRICT,
    combination_id     BIGINT, -- null when a single table is booked (BR-01)
    source             VARCHAR(10)  NOT NULL DEFAULT 'ONLINE'
                       CHECK (source IN ('ONLINE', 'PHONE', 'WALK_IN')),
    status             VARCHAR(30)  NOT NULL
                       CHECK (status IN ('PENDING_VERIFICATION', 'BOOKED', 'CONFIRMED', 'COMPLETED',
                                         'NO_SHOW', 'CANCELLED_BY_CUSTOMER', 'CANCELLED_BY_RESTAURANT',
                                         'AUTO_CANCELLED')),
    party_size         INTEGER      NOT NULL CHECK (party_size > 0),
    starts_at          TIMESTAMPTZ  NOT NULL,
    ends_at            TIMESTAMPTZ  NOT NULL,
    blocked_until      TIMESTAMPTZ  NOT NULL,
    guest_first_name   VARCHAR(100) NOT NULL,
    guest_last_name    VARCHAR(100) NOT NULL,
    guest_email        CITEXT,
    guest_phone        VARCHAR(20),
    notes              VARCHAR(500),
    reschedule_count   INTEGER      NOT NULL DEFAULT 0 CHECK (reschedule_count >= 0),
    hold_expires_at    TIMESTAMPTZ,
    verified_at        TIMESTAMPTZ,
    reminder_sent_at   TIMESTAMPTZ,
    confirmed_at       TIMESTAMPTZ,
    checked_in_at      TIMESTAMPTZ,
    cancelled_at       TIMESTAMPTZ,
    cancel_reason_code VARCHAR(30),
    cancel_reason_text VARCHAR(500),
    created_by_user_id BIGINT       REFERENCES users (id) ON DELETE RESTRICT,
    created_at         TIMESTAMPTZ  NOT NULL DEFAULT now(),
    updated_at         TIMESTAMPTZ  NOT NULL DEFAULT now(),
    version            INTEGER      NOT NULL DEFAULT 0,
    UNIQUE (id, restaurant_id),
    FOREIGN KEY (combination_id, restaurant_id)
        REFERENCES table_combinations (id, restaurant_id) ON DELETE RESTRICT,
    CHECK (ends_at > starts_at),
    CHECK (blocked_until >= ends_at),
    CONSTRAINT bookings_hold_only_while_pending
        CHECK ((status = 'PENDING_VERIFICATION') = (hold_expires_at IS NOT NULL)),
    CONSTRAINT bookings_cancelled_has_timestamp
        CHECK (status NOT LIKE '%CANCELLED%' OR cancelled_at IS NOT NULL)
);

CREATE TABLE booking_tables (
    booking_id    BIGINT    NOT NULL,
    table_id      BIGINT    NOT NULL,
    restaurant_id BIGINT    NOT NULL,
    period        TSTZRANGE NOT NULL, -- filled by trigger
    blocks_table  BOOLEAN   NOT NULL, -- filled by trigger
    PRIMARY KEY (booking_id, table_id),
    FOREIGN KEY (booking_id, restaurant_id)
        REFERENCES bookings (id, restaurant_id) ON DELETE CASCADE,
    FOREIGN KEY (table_id, restaurant_id)
        REFERENCES restaurant_tables (id, restaurant_id) ON DELETE RESTRICT,
    CONSTRAINT booking_tables_no_overlap
        EXCLUDE USING gist (table_id WITH =, period WITH &&) WHERE (blocks_table)
);

CREATE TABLE booking_access_tokens (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    booking_id BIGINT      NOT NULL REFERENCES bookings (id) ON DELETE CASCADE,
    token_hash BYTEA       NOT NULL UNIQUE,
    expires_at TIMESTAMPTZ NOT NULL,
    revoked_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE verification_codes (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    purpose     VARCHAR(20) NOT NULL CHECK (purpose IN ('BOOKING', 'HISTORY_LOGIN')),
    email       CITEXT      NOT NULL,
    booking_id  BIGINT      REFERENCES bookings (id) ON DELETE RESTRICT,
    code_hash   BYTEA       NOT NULL,
    expires_at  TIMESTAMPTZ NOT NULL,
    attempts    SMALLINT    NOT NULL DEFAULT 0 CHECK (attempts <= 5),
    consumed_at TIMESTAMPTZ,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    CHECK (purpose <> 'BOOKING' OR booking_id IS NOT NULL)
);

CREATE TABLE booking_events (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    booking_id    BIGINT      NOT NULL REFERENCES bookings (id) ON DELETE RESTRICT,
    event_type    VARCHAR(30) NOT NULL,
    from_status   VARCHAR(30),
    to_status     VARCHAR(30),
    changes       JSONB,
    actor_type    VARCHAR(10) NOT NULL CHECK (actor_type IN ('CUSTOMER', 'STAFF', 'SYSTEM')),
    actor_user_id BIGINT      REFERENCES users (id) ON DELETE RESTRICT,
    reason        VARCHAR(500),
    created_at    TIMESTAMPTZ NOT NULL DEFAULT now(),
    CHECK (actor_type <> 'STAFF' OR actor_user_id IS NOT NULL)
);

CREATE TABLE idempotency_keys (
    key             UUID         NOT NULL,
    endpoint        VARCHAR(100) NOT NULL,
    request_hash    BYTEA        NOT NULL,
    response_status SMALLINT     NOT NULL,
    response_body   JSONB        NOT NULL,
    created_at      TIMESTAMPTZ  NOT NULL DEFAULT now(),
    PRIMARY KEY (key, endpoint)
);

-- ---------------------------------------------------------------------------
-- Staff memberships and tokens
-- ---------------------------------------------------------------------------
CREATE TABLE restaurant_memberships (
    user_id       BIGINT      NOT NULL REFERENCES users (id) ON DELETE RESTRICT,
    restaurant_id BIGINT      NOT NULL REFERENCES restaurants (id) ON DELETE RESTRICT,
    role          VARCHAR(10) NOT NULL CHECK (role IN ('OWNER', 'HOST')),
    created_at    TIMESTAMPTZ NOT NULL DEFAULT now(),
    PRIMARY KEY (user_id, restaurant_id)
);

CREATE TABLE refresh_tokens (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id        BIGINT      NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    token_hash     BYTEA       NOT NULL UNIQUE,
    family_id      UUID        NOT NULL,
    expires_at     TIMESTAMPTZ NOT NULL,
    revoked_at     TIMESTAMPTZ,
    replaced_by_id BIGINT      REFERENCES refresh_tokens (id) ON DELETE RESTRICT,
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE user_action_tokens (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id     BIGINT      NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    purpose     VARCHAR(20) NOT NULL CHECK (purpose IN ('INVITATION', 'PASSWORD_RESET')),
    token_hash  BYTEA       NOT NULL UNIQUE,
    expires_at  TIMESTAMPTZ NOT NULL,
    consumed_at TIMESTAMPTZ,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- ---------------------------------------------------------------------------
-- Audit, notifications and events
-- ---------------------------------------------------------------------------
CREATE TABLE audit_log (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    restaurant_id BIGINT      REFERENCES restaurants (id) ON DELETE RESTRICT,
    actor_user_id BIGINT      NOT NULL REFERENCES users (id) ON DELETE RESTRICT,
    action        VARCHAR(40) NOT NULL,
    entity_type   VARCHAR(40) NOT NULL,
    entity_uuid   UUID,
    changes       JSONB,
    created_at    TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE notifications (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    uuid            UUID        NOT NULL DEFAULT gen_random_uuid() UNIQUE,
    source_event_id UUID        NOT NULL,
    booking_id      BIGINT      REFERENCES bookings (id) ON DELETE RESTRICT,
    type            VARCHAR(40) NOT NULL,
    recipient       CITEXT      NOT NULL,
    status          VARCHAR(10) NOT NULL CHECK (status IN ('PENDING', 'SENT', 'FAILED')),
    attempts        SMALLINT    NOT NULL DEFAULT 0,
    next_attempt_at TIMESTAMPTZ,
    last_error      VARCHAR(500),
    sent_at         TIMESTAMPTZ,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (source_event_id, type)
);

CREATE TABLE outbox_events (
    id           UUID         PRIMARY KEY, -- becomes the eventId
    sequence     BIGINT       GENERATED ALWAYS AS IDENTITY,
    topic        VARCHAR(100) NOT NULL,
    message_key  VARCHAR(100) NOT NULL,
    event_type   VARCHAR(50)  NOT NULL,
    payload      JSONB        NOT NULL,
    created_at   TIMESTAMPTZ  NOT NULL DEFAULT now(),
    published_at TIMESTAMPTZ
);

-- ---------------------------------------------------------------------------
-- Triggers: updated_at
-- ---------------------------------------------------------------------------
CREATE TRIGGER trg_users_updated_at               BEFORE UPDATE ON users               FOR EACH ROW EXECUTE FUNCTION set_updated_at();
CREATE TRIGGER trg_restaurants_updated_at         BEFORE UPDATE ON restaurants         FOR EACH ROW EXECUTE FUNCTION set_updated_at();
CREATE TRIGGER trg_restaurant_settings_updated_at BEFORE UPDATE ON restaurant_settings FOR EACH ROW EXECUTE FUNCTION set_updated_at();
CREATE TRIGGER trg_dining_areas_updated_at        BEFORE UPDATE ON dining_areas        FOR EACH ROW EXECUTE FUNCTION set_updated_at();
CREATE TRIGGER trg_restaurant_tables_updated_at   BEFORE UPDATE ON restaurant_tables   FOR EACH ROW EXECUTE FUNCTION set_updated_at();
CREATE TRIGGER trg_table_combinations_updated_at  BEFORE UPDATE ON table_combinations  FOR EACH ROW EXECUTE FUNCTION set_updated_at();
CREATE TRIGGER trg_customers_updated_at           BEFORE UPDATE ON customers           FOR EACH ROW EXECUTE FUNCTION set_updated_at();
CREATE TRIGGER trg_bookings_updated_at            BEFORE UPDATE ON bookings            FOR EACH ROW EXECUTE FUNCTION set_updated_at();

-- ---------------------------------------------------------------------------
-- Triggers: keep booking_tables.period / blocks_table in sync with bookings
-- ---------------------------------------------------------------------------
CREATE FUNCTION booking_status_blocks_table(p_status VARCHAR) RETURNS boolean
LANGUAGE sql IMMUTABLE AS $$
    SELECT p_status IN ('PENDING_VERIFICATION', 'BOOKED', 'CONFIRMED', 'COMPLETED');
$$;

-- A new booking_tables row takes its values from the booking.
CREATE FUNCTION fill_booking_table_period() RETURNS trigger
LANGUAGE plpgsql AS $$
BEGIN
    SELECT tstzrange(b.starts_at, b.blocked_until, '[)'), booking_status_blocks_table(b.status)
      INTO NEW.period, NEW.blocks_table
      FROM bookings b
     WHERE b.id = NEW.booking_id
       FOR SHARE;
    RETURN NEW;
END;
$$;

CREATE TRIGGER trg_booking_tables_fill_period
    BEFORE INSERT ON booking_tables
    FOR EACH ROW EXECUTE FUNCTION fill_booking_table_period();

-- Later changes to the booking are copied to its existing rows.
CREATE FUNCTION sync_booking_tables() RETURNS trigger
LANGUAGE plpgsql AS $$
BEGIN
    UPDATE booking_tables
       SET period       = tstzrange(NEW.starts_at, NEW.blocked_until, '[)'),
           blocks_table = booking_status_blocks_table(NEW.status)
     WHERE booking_id = NEW.id;
    RETURN NULL;
END;
$$;

CREATE TRIGGER trg_bookings_sync_tables
    AFTER UPDATE OF starts_at, blocked_until, status ON bookings
    FOR EACH ROW EXECUTE FUNCTION sync_booking_tables();

-- ---------------------------------------------------------------------------
-- Indexes
-- ---------------------------------------------------------------------------
CREATE INDEX idx_bookings_restaurant_starts   ON bookings (restaurant_id, starts_at);
CREATE INDEX idx_bookings_customer_starts     ON bookings (customer_id, starts_at DESC);
CREATE INDEX idx_bookings_hold_expiry         ON bookings (hold_expires_at) WHERE status = 'PENDING_VERIFICATION';
CREATE INDEX idx_bookings_booked_starts       ON bookings (starts_at) WHERE status = 'BOOKED';
CREATE INDEX idx_booking_tables_restaurant    ON booking_tables (restaurant_id);
CREATE INDEX idx_booking_events_booking       ON booking_events (booking_id, created_at);
CREATE INDEX idx_opening_hours_restaurant_day ON opening_hours (restaurant_id, day_of_week);
CREATE INDEX idx_closures_restaurant_period   ON closures USING gist (restaurant_id, tstzrange(starts_at, ends_at));
CREATE INDEX idx_restaurant_tables_active     ON restaurant_tables (restaurant_id) WHERE active;
CREATE INDEX idx_verification_codes_email     ON verification_codes (email, created_at DESC);
CREATE INDEX idx_notifications_pending        ON notifications (next_attempt_at) WHERE status = 'PENDING';
CREATE INDEX idx_outbox_events_unpublished    ON outbox_events (sequence) WHERE published_at IS NULL;
CREATE INDEX idx_audit_log_restaurant_created ON audit_log (restaurant_id, created_at DESC);

-- Foreign keys not covered by an index above, a primary key or a unique constraint
CREATE INDEX idx_closures_created_by           ON closures (created_by_user_id);
CREATE INDEX idx_restaurant_tables_area        ON restaurant_tables (area_id);
CREATE INDEX idx_combination_members_table     ON table_combination_members (table_id);
CREATE INDEX idx_bookings_combination          ON bookings (combination_id);
CREATE INDEX idx_bookings_created_by           ON bookings (created_by_user_id);
CREATE INDEX idx_booking_tables_table          ON booking_tables (table_id);
CREATE INDEX idx_booking_access_tokens_booking ON booking_access_tokens (booking_id);
CREATE INDEX idx_verification_codes_booking    ON verification_codes (booking_id);
CREATE INDEX idx_booking_events_actor          ON booking_events (actor_user_id);
CREATE INDEX idx_memberships_restaurant        ON restaurant_memberships (restaurant_id);
CREATE INDEX idx_refresh_tokens_user           ON refresh_tokens (user_id);
CREATE INDEX idx_refresh_tokens_replaced_by    ON refresh_tokens (replaced_by_id);
CREATE INDEX idx_user_action_tokens_user       ON user_action_tokens (user_id);
CREATE INDEX idx_audit_log_actor               ON audit_log (actor_user_id);
CREATE INDEX idx_notifications_booking         ON notifications (booking_id);

-- Restaurant CNPJ / restaurant registration BEGIN

-- Stored without punctuation: 14 characters, letters allowed since the 2026 format.
ALTER TABLE restaurants ADD COLUMN cnpj VARCHAR(14);

-- Restaurant CNPJ / restaurant registration END
