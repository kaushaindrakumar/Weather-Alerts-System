package com.example.safetyalerts.repository;

import com.example.safetyalerts.dto.StationSummary;
import com.example.safetyalerts.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Long> {
    @Query("""
        select new com.example.safetyalerts.dto.StationSummary(p.stationNumber,
          count(p), sum(case when p.age >= 18 then 1L else 0L end),
          sum(case when p.age < 18 then 1L else 0L end))
        from Person p group by p.stationNumber order by p.stationNumber
        """)
    List<StationSummary> stationSummaries();

    @Query("""
        select new com.example.safetyalerts.dto.StationSummary(p.stationNumber,
          count(p), sum(case when p.age >= 18 then 1L else 0L end),
          sum(case when p.age < 18 then 1L else 0L end))
        from Person p where p.stationNumber = :stationNumber group by p.stationNumber
        """)
    List<StationSummary> stationSummary(@Param("stationNumber") int stationNumber);
}
