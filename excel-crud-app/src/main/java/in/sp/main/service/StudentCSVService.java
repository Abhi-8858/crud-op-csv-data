package in.sp.main.service;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import in.sp.main.entity.StudentCSV;
import in.sp.main.repository.StudentCSVRepository;
import in.sp.main.util.CSVHelper;

@Service
public class StudentCSVService {

    private  StudentCSVRepository repo;

    public StudentCSVService(StudentCSVRepository repo) {
        this.repo = repo;
    }

    // UPLOAD CSV
    public String uploadCSV(MultipartFile file) {
        try {
            InputStream is = file.getInputStream();
            List<StudentCSV> list = CSVHelper.csvToStudents(is);
            repo.saveAll(list);
            return "Uploaded: " + list.size();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    // DOWNLOAD CSV
    public ByteArrayInputStream downloadCSV() {
        return CSVHelper.studentsToCSV(repo.findAll());
    }

    // SAVE
    public StudentCSV save(StudentCSV s) {
        return repo.save(s);
    }

    // GET ALL
    public List<StudentCSV> getAll() {
        return repo.findAll();
    }

    // GET BY ID ✅ FIXED
    public StudentCSV getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found: " + id));
    }

    // UPDATE
    public StudentCSV update(Long id, StudentCSV s) {

        StudentCSV existing = getById(id);

        existing.setName(s.getName());
        existing.setEmail(s.getEmail());
        existing.setPhonenumber(s.getPhonenumber());
        existing.setCountry(s.getCountry());
        existing.setCity(s.getCity());
        existing.setPincode(s.getPincode());
        existing.setStreet(s.getStreet());
       
        return repo.save(existing);
    }

    // DELETE
    public String delete(Long id) {
        repo.delete(getById(id));
        return "Deleted: " + id;
    }
}