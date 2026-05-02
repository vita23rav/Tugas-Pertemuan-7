public class StudentRegistration {

    public void register(String nama, int umur) 
            throws InvalidNameException, InvalidAgeException {

        // Validasi nama
        if (nama == null || nama.isEmpty()) {
            // Nama kosong tidak valid karena sistem butuh identitas mahasiswa
            throw new InvalidNameException("Nama tidak boleh kosong!");
        }

        // Validasi umur
        if (umur < 16 || umur > 60) {
            // Umur di luar rentang tidak memenuhi syarat universitas
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!");
        }

        System.out.println("Pendaftaran Mahasiswa " + nama + " Berhasil!");
    }
}
