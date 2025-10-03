package com.pluralsight;

import java.lang.reflect.Array;

public class TestStatistics {
    public static void main(String[] args) {
        int[] scores = {22, 44, 55, 66, 77, 88, 99, 10, 38, 78};
        int sum = 0;
        for (int score:scores) {
            sum+=score;
        }

        float avg = (float) sum/ scores.length;

        System.out.println(avg);

        int highScore = scores[0];
        for (int i = 0; i < scores.length-1; i++) {
            if (highScore < scores[i+1]){
                highScore = scores[i+1];
            }
        }

        System.out.println(highScore);

        int lowScore = scores[0];
        for (int i = 0; i < scores.length-1; i++) {
            if (lowScore > scores[i+1]){
                lowScore = scores[i+1];
            }
        }

        System.out.println(lowScore);

    }
}
