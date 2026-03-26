package com.magic.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.magic.domain.Builderproject;
import com.magic.repository.BuilderprojectRepository;

@Service
public class BuilderprojectService {

    @Autowired
    private BuilderprojectRepository builderprojectrepository;

    public void saveProject(Builderproject project) {
    	builderprojectrepository.save(project);
    }

    public List<Builderproject> getAllProjects() {
        return builderprojectrepository.findAllByOrderByFeaturedDescIdDesc();
    }

    public Builderproject getById(Long id) {
        return builderprojectrepository.findById(id).orElse(null);
    }
    
    public long countAllBuilders() {
        return builderprojectrepository.count();
    }
    public void deleteProject(Long id) {
        builderprojectrepository.deleteById(id);
    }

	
	public void updateApprovalStatus(Long id, Builderproject.Status status) {

	    Builderproject builder = builderprojectrepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Builder Project not found"));

	    builder.setApprovalStatus(status);

	    builderprojectrepository.save(builder);
	}
	
	public long countApproved() {
	    return builderprojectrepository.countByApprovalStatus(Builderproject.Status.APPROVED);
	}

	public long countPending() {
	    return builderprojectrepository.countByApprovalStatus(Builderproject.Status.PENDING);
	}

	public long countRejected() {
	    return builderprojectrepository.countByApprovalStatus(Builderproject.Status.REJECTED);
	}


}