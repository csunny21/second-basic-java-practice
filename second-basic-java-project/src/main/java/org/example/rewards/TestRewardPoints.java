package org.example.rewards;

public class TestRewardPoints {

    // class that can have a method create the object of other class - communication //
    // objects can communicate with other objects - OOP//

    public static void main(String[] args) {

       // RewardPoints rewardPoints = new RewardPoints();
       // rewardPoints.applyRewardPoints();
            RewardPoints rpObj1 = new RewardPoints(); //point value = 0
            RewardPoints rpObj2 = new RewardPoints(200); // point value = 200
            RewardPoints rpObj3 = new RewardPoints(400); // point value = 400

        System.out.println("rpObj1 points =" + rpObj1.points);
        System.out.println("rpObj2 points =" + rpObj2.points);
        System.out.println("rpObj3 points =" + rpObj3.points);

        rpObj1.calculatePoints();
        rpObj2.calculatePoints();
        rpObj3.calculatePoints();

    }
}
