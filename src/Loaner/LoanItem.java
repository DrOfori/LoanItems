package Loaner;

    // Superklasse for låneobjekter
    class LoanItem {
        protected String title;
        protected String type;

        public LoanItem(String title, String type) {
            this.title = title;
            this.type = type;
        }

        public String getInfo() {
            return "Type: " + type + "\tTitel: " + title;
        }
    }
