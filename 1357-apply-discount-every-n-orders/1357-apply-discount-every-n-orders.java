class Cashier {

    int productsArray[];
    int pricesArray[];
    int discountedPerson;
    int discountPercent;
    int personCount = 1;

    Map<Integer, Integer> map = new HashMap<>();
    

    public Cashier(int n, int discount, int[] products, int[] prices) 
    {
        this.productsArray = products;
        this.pricesArray = prices;
        this.discountedPerson = n;
        this.discountPercent = discount;

        for(int i=0;i<products.length;i++)
        map.put(productsArray[i], pricesArray[i]);
    }
    
    public double getBill(int[] product, int[] amount) 
    {
        double sum = 0;
        for(int i=0;i<product.length;i++)
        {
            sum += map.get(product[i]) * amount[i];
        }

        if(personCount == discountedPerson)
        {
            sum = sum * ((100.0 - discountPercent) / 100.0);
            personCount = 0;
        }

        personCount++;

        return sum;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */