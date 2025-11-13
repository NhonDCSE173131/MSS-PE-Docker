package pe.msblindbox_studentcode.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.msblindbox_studentcode.entity.BlindBoxCategory;
import pe.msblindbox_studentcode.repo.CategoryRepository;
import pe.msblindbox_studentcode.service.ICategoryService;

import java.util.List;

@Service @RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryServiceImpl implements ICategoryService {
    private final CategoryRepository repo;
    @Override public List<BlindBoxCategory> list() { return repo.findAll(); }
}