class Solution04 {
    public boolean lemonadeChange(int[] bills) {

        // first customer must pay with 5, otherwise no change possible
        if (bills[0] != 5) {
            return false;
        }

        int count5 = 0;   // number of five dollar bills
        int count10 = 0;  // number of ten dollar bills

        for (int i = 0; i < bills.length; i++) {

            if (bills[i] == 5) {
                // no change needed, just collect a five
                count5++;
            } 
            else if (bills[i] == 10) {
                // need to give one five as change
                if (count5 == 0) return false;
                count5--;
                count10++;
            } 
            else {   // bills[i] is 20

                // prefer giving one ten and one five as change
                if (count10 > 0 && count5 > 0) {
                    count10--;
                    count5--;
                } 
                // otherwise give three fives
                else if (count5 >= 3) {
                    count5 -= 3;
                } 
                // cannot give change at all
                else {
                    return false;
                }
            }
        }

        // successfully gave change to all customers
        return true;
    }
}
