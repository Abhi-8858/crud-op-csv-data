package in.sp.main.controller;

import java.io.ByteArrayInputStream;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import in.sp.main.entity.StudentCSV;
import in.sp.main.service.StudentCSVService;

@RestController
@RequestMapping("/csv/students")
public class StudentCSVController {

	private final StudentCSVService service;

	public StudentCSVController(StudentCSVService service) {
		this.service = service;
	}

	// ================= CSV UPLOAD =================
	@PostMapping("/upload")
	public String uploadCSV(@RequestParam("file") MultipartFile file) {
		return service.uploadCSV(file);
	}

	// ================= CSV DOWNLOAD =================
	@GetMapping("/download")
	public ResponseEntity<byte[]> downloadCSV() {
		ByteArrayInputStream stream = service.downloadCSV();

		return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=students.csv")
				.contentType(MediaType.parseMediaType("text/csv")).body(stream.readAllBytes());
	}

	// ================= INSERT =================
	@PostMapping
	public StudentCSV save(@RequestBody StudentCSV student) {
		return service.save(student);
	}

	// ================= GET ALL =================
	@GetMapping
	public List<StudentCSV> getAll() {
		return service.getAll();
	}

	// ================= GET BY ID =================
	@GetMapping("/{id}")
	public StudentCSV getById(@PathVariable Long id) {
		return service.getById(id);
	}

	// ================= UPDATE =================
	@PutMapping("/{id}")
	public StudentCSV update(@PathVariable Long id, @RequestBody StudentCSV student) {
		return service.update(id, student);
	}

	// ================= DELETE =================
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		return service.delete(id);
	}
}
