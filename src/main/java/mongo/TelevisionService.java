package mongo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TelevisionService {
@Autowired
private TelevisionRepo repo;

public Television save(Television entity) {
	return repo.save(entity);
}

public List<Television> findAll() {
	return repo.findAll();
}

public Television findById(int id) {
	return repo.findById(id).orElse(null);
}

public void deleteById(int id) {
	repo.deleteById(id);
}
}
