package com.example.pricing;

import java.util.List;

public final class OrderPricer
{
private static final double DISCOUNT_THRESHOLD = 100.0;
private static final double DISCOUNT_RATE = 0.90;
private static final double TAX_MULTIPLIER = 1.08;

public double total(List<LineItem> items)
{
double subtotal = 0.0;
for (LineItem item : items)
subtotal += item.lineTotal();
double discounted = subtotal >= DISCOUNT_THRESHOLD ? subtotal * DISCOUNT_RATE : subtotal;
return discounted * TAX_MULTIPLIER;
}
}