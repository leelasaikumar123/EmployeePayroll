package com.bridgelabzs;

import java.io.FileWriter;
import java.io.IOException;

public class FileService {
    public String savePayslipAStringText(PaySlipClass payslip) {
        String fileName = "Payslip_" + payslip.getEmpId() + "_" +
                System.currentTimeMillis() + ".txt";
        try {
            FileWriter fw = new FileWriter(fileName);
            fw.write(payslip.toString());
            fw.close();

        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return fileName;
    }

    public String savePayslipAStringPDF(PaySlipClass payslip) {
        String fileName = "Payslip_" + payslip.getEmpId() + "_" +
                System.currentTimeMillis() + ".pdf";
        try {
            FileWriter fw = new FileWriter(fileName);
            fw.write(payslip.toString());
            fw.close();

        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return fileName;
    }
}
