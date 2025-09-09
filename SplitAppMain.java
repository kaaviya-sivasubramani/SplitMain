package empty;

import java.util.HashMap;
import java.util.Map;
public class SplitAppMain {
public static void main(String[] args) {
   // Members
   Member m1 = new Member("M1", "Rahul", "rahul@mail.com", 1000);
   Member m2 = new Member("M2", "Abi", "abi@mail.com", 1000);
   Member m3 = new Member("M3", "Kiran", "kiran@mail.com", 1000);

   // Group
   Group trip = new Group("G1", "Trip");
   trip.addMember(m1);
   trip.addMember(m2);
   trip.addMember(m3);

   // Expenses
   EqualSplit e1 = new EqualSplit("E1", m1, 300, "Dinner");
   trip.addExpense(e1);

   Map<Member, Double> percentMap = new HashMap<>();
   percentMap.put(m1, 20.0);
   percentMap.put(m2, 30.0);
   percentMap.put(m3, 50.0);
   PercentSplit e2 = new PercentSplit("E2", m2, 600, "Hotel", percentMap);
   trip.addExpense(e2);

   Map<Member, Double> exactMap = new HashMap<>();
   exactMap.put(m1, 100.0);
   exactMap.put(m2, 200.0);
   exactMap.put(m3, 300.0);
   ExactSplit e3 = new ExactSplit("E3", m3, 600, "Cab", exactMap);
   trip.addExpense(e3);

   // Split Service
   SplitService service = new SplitService(trip);
   service.calculateBalances();
   service.showBalances();
   service.settleBalances();
}
}

