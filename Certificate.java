public interface Certificate {
    void setMedicalCertificate(int year, String doctorSurname);
    int getCertificateYear();
    String getDoctorSurname();
}