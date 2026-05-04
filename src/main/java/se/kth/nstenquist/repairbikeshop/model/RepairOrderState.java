package se.kth.nstenquist.repairbikeshop.model;

/**
 * Represents the possible states a repair order can be in.
 */
public enum RepairOrderState {
    NEWLY_CREATED,
    READY_FOR_APPROVAL,
    REJECTED,
    ACCEPTED,
    COMPLETED,
    PAYED
}
