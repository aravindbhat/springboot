package com.aravind.cruddemo.service;

import com.aravind.cruddemo.entity.Clan;
import com.aravind.cruddemo.repository.MainRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
public class MainService {

    @Autowired
    MainRepository repo;

    public Clan add(Clan clan){
        return repo.save(clan);
    }

    public Iterable<Clan> getClans(){
        return repo.findAll();
    }
    public Optional<Clan> getClanByName(String name){
        return repo.findByName(name);
    }

    public String deleteClan(int id){
         repo.deleteById(id);
         return "SUCCESS";
    }

    public Optional<Clan> updateClan(Clan clan) throws Exception{
        Optional<Clan> clanFromDatabase=repo.findById(clan.getId());
        System.out.println("Clan from database: "+clanFromDatabase);
        int noOfRowsUpdated=0;
        if(!clanFromDatabase.isEmpty() )
        {
            noOfRowsUpdated=repo.updateClan(clanFromDatabase.get().getId(), clan.getName(), clan.getCreated_at());
        }
        System.out.println("Number of Rows update: "+noOfRowsUpdated);
        System.out.println("data from req: " + clan);
        return repo.findByName(clan.getName());
    }

}
