package in.sp.main.util;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;

import in.sp.main.entity.StudentCSV;

public class CSVHelper {

    // ================= CSV → LIST =================
    public static List<StudentCSV> csvToStudents(InputStream is) {

        List<StudentCSV> list = new ArrayList<>();

        try (
                BufferedReader reader = new BufferedReader(new InputStreamReader(is));
                CSVReader csvReader = new CSVReader(reader)
        ) {
            String[] row;

            // skip header
            csvReader.readNext();

            while ((row = csvReader.readNext()) != null) {

                // Minimum 7 columns expected (ID optional)
                if (row.length < 7) continue;

                StudentCSV s = new StudentCSV();

                /*
                 CSV FORMAT EXPECTED:
                 Id,Name,Email,Phone,Country,City,Pincode,Street

                 BUT ID ignore karenge upload me
                */

                int startIndex = (row.length == 8) ? 1 : 0;

                s.setName(row[startIndex]);
                s.setEmail(row[startIndex + 1]);
                s.setPhonenumber(row[startIndex + 2]);
                s.setCountry(row[startIndex + 3]);
                s.setCity(row[startIndex + 4]);
                s.setPincode(row[startIndex + 5]);
                s.setStreet(row[startIndex + 6]);

                list.add(s);
            }

        } catch (Exception e) {
            throw new RuntimeException("CSV read error: " + e.getMessage());
        }

        return list;
    }

    // ================= LIST → CSV =================
    public static ByteArrayInputStream studentsToCSV(List<StudentCSV> students) {

        try (
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                CSVWriter writer = new CSVWriter(new OutputStreamWriter(out))
        ) {

            // ✅ Header with ID
            String[] header = {
                    "Id","Name","Email","Phone","Country","City","Pincode","Street"
            };
            writer.writeNext(header);

            // ✅ Data with ID
            for (StudentCSV s : students) {

                String[] data = {
                        String.valueOf(s.getId()),   // ✅ FIX: ID added
                        safe(s.getName()),
                        safe(s.getEmail()),
                        safe(s.getPhonenumber()),
                        safe(s.getCountry()),
                        safe(s.getCity()),
                        safe(s.getPincode()),
                        safe(s.getStreet())
                };

                writer.writeNext(data);
            }

            writer.flush();
            return new ByteArrayInputStream(out.toByteArray());

        } catch (Exception e) {
            throw new RuntimeException("CSV write error: " + e.getMessage());
        }
    }

    // ================= NULL SAFETY =================
    private static String safe(Object val) {
        return val == null ? "" : val.toString();
    }
}