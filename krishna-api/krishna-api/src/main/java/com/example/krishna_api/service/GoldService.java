package com.example.krishna_api.service;

import com.example.krishna_api.model.CustomerDetail;
import com.example.krishna_api.model.GoldDTO;
import com.example.krishna_api.model.GoldDetail;
import com.example.krishna_api.model.GoldRequest;
import com.example.krishna_api.repo.GoldRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


@Service
public class GoldService {

    @Autowired
    GoldRepo repo;

    private final String uploadDir = "/upload/gold";

    public List<GoldDetail> addgolddetail(GoldRequest request, CustomerDetail saved, List<MultipartFile> goldImage) throws Exception {

        Files.createDirectories(Paths.get(uploadDir));

        List<GoldDetail> savedGold = new ArrayList<>();

        Iterator<MultipartFile> it = (goldImage!=null) ? goldImage.iterator() : List.<MultipartFile>of().iterator();

        for (GoldDTO dto : request.getGoldDetail()) {
            GoldDetail item = new GoldDetail();

            item.setGoldid(String.valueOf(dto.getGoldid()));
            item.setGoldtype(dto.getGoldtype());
            item.setNoofitems(String.valueOf(dto.getNoofitems()));
            item.setGoldweight(String.valueOf(dto.getGoldweight()));
            item.setPurity(dto.getPurity());
            item.setNetweight(String.valueOf(dto.getNetweight()));
            item.setDescription(dto.getDescription());
            item.setCustomer(saved);

            if (it.hasNext()) {
                MultipartFile file = it.next();
                String name = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                Path path = Paths.get(uploadDir, name);
                Files.write(path, file.getBytes());
                item.setImages(path.toString());
            }

            GoldDetail saveditem = repo.save(item);
            savedGold.add(saveditem);
        }
        return savedGold;



    }
}
