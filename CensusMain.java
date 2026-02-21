package org.example;

public class CensusMain {
    public  static void main(String[] args) {
        try{
            StateCensusAnalyzer analyzer=new StateCensusAnalyzer();
            int count=analyzer.loadCensusData("CensusState.csv");
            System.out.println("Total number of Records: "+count);
        }catch (Exception e){
            e.getStackTrace();
        }
    }
}
