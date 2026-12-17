package kh.edu.istad.m2stockms.model;

public enum StockTransactionType {
    STOCK_IN,
    STOCK_OUT,
    ADJUST // mean when the user cancel order and we put it in or out
}
