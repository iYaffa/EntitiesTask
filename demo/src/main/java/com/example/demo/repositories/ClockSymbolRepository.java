package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.entites.ClockSymbol;

public interface ClockSymbolRepository extends CrudRepository<ClockSymbol, Long> {

    List<ClockSymbol> findByClockTerminalId(long clockTerminalId);
}
