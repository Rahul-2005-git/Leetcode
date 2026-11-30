class Cashier {

    int n;
    int discount;
    // int [] products;
    // int [] prices;
    HashMap<Integer, Integer> priceMap=new HashMap<>();
    int count=0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;

        for(int i=0;i<products.length;i++){

        priceMap.put(products[i],prices[i]);
        }
        
    }
    
    public double getBill(int[] product, int[] amount) {
        double totalPrice=0;
        int price;
        for(int i=0;i<product.length;i++){
            price= amount[i]*priceMap.get(product[i]);
            totalPrice+=(double)price;
        }
        
        
        if(++count%n==0){
            totalPrice=totalPrice*(100-discount)/100.0;

        }

        return totalPrice;

        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */