package pe.msbrand_studentcode.service;

import pe.msbrand_studentcode.dto.BrandBlindBoxUpsertRequest;

public interface IBrandBlindBoxService {
    void upsert(BrandBlindBoxUpsertRequest req);   // tạo mới hoặc cập nhật mirror
    void delete(Integer blindBoxId);               // xoá mirror theo id nguồn
}