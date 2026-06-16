package com.example.pricing;

import java.util.List;

public final class OrderPricer
{
public double total(List<LineItem> items)
{
double subtotal = 0.0;
for (LineItem item : items)
subtotal += item.lineTotal();
return subtotal;
}
}