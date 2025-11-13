package pe.msblindbox_studentcode.service;

import pe.msblindbox_studentcode.dto.BlindBoxViewDTO;
import pe.msblindbox_studentcode.dto.UpsertBlindBoxRequest;

import java.util.List;

public interface IBlindBoxService {
    List<BlindBoxViewDTO> list();
    BlindBoxViewDTO add(UpsertBlindBoxRequest req);
    BlindBoxViewDTO update(Integer id, UpsertBlindBoxRequest req);
    void delete(Integer id);
}