package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CSVStateCensus {
    public List<StateCensus> loadCSV(String fileName) throws  CensusAnalyzerException {
       //TVC 1.3 fileCheck
        if (!fileName.endsWith(".csv")) {
            throw new CensusAnalyzerException("Incorrect file type");
        }
        List<StateCensus> list=new ArrayList<>();
        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream("StateCensus.csv");
            if (is == null) {
                throw new CensusAnalyzerException("FILE NOT FOUND");
            }
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            //tc 1.5 header check
            String header = br.readLine();
            if (!header.equals("SrNo,StateName,TIN,StateCode")) {
                throw new CensusAnalyzerException("Incorrect CSV header");
            }
            String line;
            while ((line = br.readLine()) != null) {
                //TC 1.4 delimter Check
                if (!line.contains(",")) {
                    throw new CensusAnalyzerException("Incorrect CSV delimiter");
                }
                //moving from file to object
                String[] data = line.split(",");
                StateCensus census = new StateCensus(
                        Integer.parseInt(data[0].trim()),
                        data[1].trim(),
                        Integer.parseInt(data[2].trim()),
                        data[3].trim()
                );
                list.add(census);
            }
            //reader close
            br.close();
        }catch (IOException e){
            throw new CensusAnalyzerException("Unable to read csv file");
        }
        return list;
    }
}
