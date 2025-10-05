package com.aravind.cruddemo.controller;

import com.aravind.cruddemo.entity.Clan;
import com.aravind.cruddemo.service.MainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.Iterator;
import java.util.Optional;

@RestController
public class MainController {

    @Autowired
    MainService service;
    @RequestMapping(method = RequestMethod.GET, path = "/healtcheck")
    public String helathcheck(){
        System.out.println("It Is healthy!!!!");
        return "Application is healthy!!!";
    }
    @GetMapping(path="/getclans")
    public Iterable<Clan> getclans(){
        System.out.println("IN getclans");
        return service.getClans();
    }
    @PostMapping(path="/addclan")
    public Clan addclans(@RequestBody Clan clan){
        System.out.println("In Addclan");
        return service.add(clan);
    }
    @PostMapping(path="/addclanUsingRequestParams")
    public Clan addclansUsingRequestParams(@RequestParam int id, @RequestParam String name){
        Timestamp created_at=new Timestamp(System.currentTimeMillis());
        Clan clan=new Clan(id, name, created_at);
        System.out.println("In Addclan");
        return service.add(clan);
    }

    @GetMapping(path="/getclans/{name}")
    public Optional<Clan> getClanByName(@PathVariable("name") String name){
        System.out.println("getClanByName");
        return service.getClanByName(name);
    }

    @PutMapping(path="/updateclan")
    public Optional<Clan> updateClan(@RequestParam int id, @RequestParam String name) throws Exception{
        Timestamp created_at=new Timestamp(System.currentTimeMillis());
        Clan clan=new Clan(id, name, created_at);
        return service.updateClan(clan);


    }
    @DeleteMapping(path="/deleteclan/{id}")
    public Iterable<Clan> deleteClanById(@PathVariable("id") int id){
        String result=service.deleteClan(id);
        if(result.equalsIgnoreCase("success")){
            return service.getClans();
        }
        return new Iterable<Clan>() {
            @Override
            public Iterator<Clan> iterator() {
                return null;
            }
        };
    }





}
