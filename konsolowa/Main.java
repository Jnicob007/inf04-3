import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    /*
    **********************************************************************
    nazwa funkcji:      fillTheArray()
    opis funkcji:       funkcja służy do wypełnienia arraya podanego w pierwszym parametrze funkcji (arr) losowaniami 6 różnych liczb, których liczba jest określana parametrem drugim (amount)
    parametry:          arr - parametr typu ArrayList<ArrayList<Integer>>. Jest to dwuwymiarowy arraylist, do którego zapisujemy poszczególne losowania liczb
                        amount - parametr typu int, którego zadaniem jest określenie liczby losowań, które należy później wprowadzic do arraylisty podanej w parametrze pierwszym (arr)
    zwracany typ i opis: brak
    autor: 00000000000
    **********************************************************************
     */
    public static void fillTheArray(ArrayList<ArrayList<Integer>> arr, int amount) {
        for(int i = 0; i < amount; i++){
            ArrayList<Integer> row = new ArrayList<>();
            int counter = 0;
            while(counter < 6){
                int random = (int)(Math.random() * 49 + 1);

                if(!row.contains(random)){
                    row.add(random);
                    counter++;
                }
            }
            arr.add(row);
        }
    }

    public static void displayTheArray(ArrayList<ArrayList<Integer>> arr){
        ArrayList<Integer> countingEveryNumberAppearance = new ArrayList<>();
        for(int i = 0; i < 49; i++){
            countingEveryNumberAppearance.add(0);
        }
        for(int i = 0; i < arr.size(); i++){
            System.out.print("Losowanie " + (i + 1) + ": ");
            for(int j = 0; j < arr.get(i).size(); j++){
                int number = arr.get(i).get(j);
                countingEveryNumberAppearance.set((number - 1), countingEveryNumberAppearance.get(number - 1) + 1);
                System.out.print(number + " ");
            }
            System.out.println("");
        }

        for(int i = 0; i < countingEveryNumberAppearance.size(); i++){
            System.out.println("Wystąpienia liczby " + (i + 1) + ": " + countingEveryNumberAppearance.get(i));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> draws = new ArrayList<>();
        System.out.println("Ile wygenerować losowań?");

        try{
            int counter = sc.nextInt();

            fillTheArray(draws, counter);
            displayTheArray(draws);
        }catch (NumberFormatException e){
            System.out.println("Błąd formatowania tekstu na liczbe\n" + e.getMessage());
        }
    }
}