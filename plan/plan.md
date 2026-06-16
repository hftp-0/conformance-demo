# Plan: order total with discount, tax, and rounding

`OrderPricer.total(items)` currently returns the raw subtotal. This change must
make it compute the final payable amount in three steps, applied in this order:

1. **Volume discount.** If the subtotal is 100 or more, reduce it by 10%
   (multiply by 0.90). Below 100, apply no discount.
2. **Tax.** Apply 8% sales tax to the post-discount amount (multiply by 1.08).
3. **Rounding.** Round the final amount to 2 decimal places (whole cents),
   half-up, so the returned total is always a valid currency value.

`LineItem` is unchanged. No other files should be touched.