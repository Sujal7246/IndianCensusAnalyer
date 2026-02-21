package org.example;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

public class StateCensusAnalyzer {
    public int loadCensusData(String fileName) throws  CensusAnalyzerException {
        CSVStateCensus loader=new CSVStateCensus();
        List<StateCensus> dataList=loader.loadCSV(fileName);
        int count=0;
        Iterator<StateCensus> itr=dataList.iterator();
        while (itr.hasNext()){
            itr.next();
            count++;
        }
        return count;
    }
}
