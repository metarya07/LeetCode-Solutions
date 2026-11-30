/*
 * LeetCode Problem #1357: Apply Discount Every n Orders
 * URL: https://leetcode.com/problems/apply-discount-every-n-orders/
 * Solution #1 (Java)
 * Status: Accepted
 * Runtime: 126
 * Memory: 85656000
 * Submission Date: 2026-11-30 05:21:23 UTC
 * Submission ID: 2206210674
 */

class Cashier {

    private Map<Integer, Integer> price;
    private int n;
    private int discount;
    private int customId;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customId = 0;
        this.price = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            price.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customId++;
        double payment = 0.0;

        for (int i = 0; i < product.length; i++) {
            payment += price.get(product[i]) * amount[i];
        }

        if (customId % n == 0) {
            payment -= (payment * discount) / 100.0;
        }

        return payment;
    }
}