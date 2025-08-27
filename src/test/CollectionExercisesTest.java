package org.example;

import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CollectionExerciseTests {
    @Test
    public void testMakeFruitList() {
        CollectionExercises collectionExercises = new CollectionExercises();
        ArrayList<String> fruitList = collectionExercises.makeFruitList();
        assert fruitList.size() == 5;
        assert fruitList.get(0).equals("apple");
        assert fruitList.get(1).equals("banana");
        assert fruitList.get(2).equals("cherry");
        assert fruitList.get(3).equals("date");
        assert fruitList.get(4).equals("elderberry");
    }
}