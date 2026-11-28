class BrowserHistory {

    List<String> urls = new LinkedList<>();
    int currentlyAt = 0;

    public BrowserHistory(String homepage) {
        urls.add(homepage);
    }
    
    public void visit(String url) {
        while(urls.size() - 1 != currentlyAt)
        urls.remove(urls.size() - 1);
        urls.add(url);
        currentlyAt = urls.size() - 1;
    }
    
    public String back(int steps) {
        currentlyAt = Math.max(0, currentlyAt - steps);
        return urls.get(currentlyAt);
    }
    
    public String forward(int steps) {
        currentlyAt = Math.min(urls.size() - 1, currentlyAt + steps);
        return urls.get(currentlyAt);
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */