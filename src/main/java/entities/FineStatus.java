package entities;

/**
 * UNPAID    – default when issued
 * PAID      – citizen has paid
 * CANCELLED – cancelled before payment (cannot be paid afterwards)
 */
public enum FineStatus {
    UNPAID,
    PAID,
    CANCELLED
}
