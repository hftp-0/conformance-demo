package com.example.pricing;

public record LineItem(String sku, double unitPrice, int quantity)
{
public double lineTotal()
{
return unitPrice * quantity;
}
}