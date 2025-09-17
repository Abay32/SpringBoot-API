package com.tryg.lokau2_api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tryg.lokau2_api.entity.Lokau2WorkList;

public interface Lokau2WorkListRepository extends JpaRepository<Lokau2WorkList, String> {
        // Additional query methods if needed
        /**
         * Custom query to find by type, segment, selskapsKode, and lukket with
         * conditional handling of segment.
         * Restrict unnecessary output by handling cases separately.
         */

        @Query("SELECT w FROM Lokau2WorkList w WHERE w.type = :type AND " +
                        "(w.selskapsKode = :selskapsKode AND " +
                        "(w.segment = :segment OR :segment IS NULL)) AND w.lukket = :lukket")

        List<Lokau2WorkList> findByTSSL(
                        @Param("type") String type,
                        @Param("segment") String segment,
                        @Param("selskapsKode") String selskapsKode,
                        @Param("lukket") Integer lukket);

        /**
         * Find a worklist entry by type, selskapsKode, policyHolderId, and regnr.
         * This helps in checking if an entry exists before updating.
         */
        Optional<Lokau2WorkList> findByTypeAndSelskapsKodeAndPolicyHolderIdAndRegnr(
                        String type, String selskapsKode, String policyHolderId, String regnr);
}
