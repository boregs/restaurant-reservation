package com.bookingtable.api.model.floorplan;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

import java.io.Serializable;

/**
 * Links a table to a combination it is part of.
 */
@Entity
@Table(name = "table_combination_members")
@IdClass(TableCombinationMember.Key.class)
public class TableCombinationMember {
    @Id
    private long combinationId;
    @Id
    private long tableId;
    private long restaurantId;

    public record Key(long combinationId, long tableId) implements Serializable {
    }

    protected TableCombinationMember() {
    }

    public TableCombinationMember(long combinationId,
                                  long tableId,
                                  long restaurantId) {
        this.combinationId = combinationId;
        this.tableId = tableId;
        this.restaurantId = restaurantId;
    }

    public long getCombinationId() {
        return combinationId;
    }

    public void setCombinationId(long combinationId) {
        this.combinationId = combinationId;
    }

    public long getTableId() {
        return tableId;
    }

    public void setTableId(long tableId) {
        this.tableId = tableId;
    }

    public long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(long restaurantId) {
        this.restaurantId = restaurantId;
    }
}
