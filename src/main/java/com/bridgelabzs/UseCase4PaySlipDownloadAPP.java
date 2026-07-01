package com.bridgelabzs;

public class UseCase4PaySlipDownloadAPP {
    public static void main(String[] args) {
        System.out.println("========USE CASE4 : PAYSLIP PRINT / DOWNLOAD");
        PaySlipClass original=new PaySlipClass("EMP-1001", "LEELA SAI KUMAR MEDA", "January 2026", 48500.00);
        System.out.println("Original PaySlip");
        System.out.println("PAYSLIP");
        System.out.println(original);
        FileService fs=new FileService();
        System.out.println("PAYSLIP DOWNLOAD SUCCESSFUL");
    System.out.println("Saved as a text file"+fs.savePayslipAStringText(original));
    System.out.println("Saved in the PDF :"+fs.savePayslipAStringPDF(original));
    System.out.println("Printed Payslip");
    System.out.println("PAYSLIP");
    System.out.println(original);
    }
}
