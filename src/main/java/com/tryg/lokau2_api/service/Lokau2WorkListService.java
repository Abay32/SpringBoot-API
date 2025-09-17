package com.tryg.lokau2_api.service;

import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tryg.lokau2_api.dot.WorkListResponse;
import com.tryg.lokau2_api.entity.Lokau2WorkList;
import com.tryg.lokau2_api.repository.Lokau2WorkListRepository;

@Service
public class Lokau2WorkListService {

    @Autowired
    private Lokau2WorkListRepository lokau2WorkListRepository;

    /**
     * Retrieve all worklist items.
     *
     * @return List of all Lokau2WorkLinst entities
     */
    public List<Lokau2WorkList> getAllWorklistItems() {
        return lokau2WorkListRepository.findAll();
    }

    /**
     * Retrieve worklist items filtered by 'type' and 'segment'.
     *
     * @param type    the type to filter by
     * @param segment the segment to filter by
     * @return List of Lokau2WorkLinst entities matching the filter
     */

    private static final Pattern AVTALE_PATTERN = Pattern.compile("Avtale:\\s*(\\d{6,7})");

    // Process and replace "Beskrivelse" field
    private String extractAvtalenr(String beskrivelse) {
        Matcher matcher = AVTALE_PATTERN.matcher(beskrivelse);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    private String getCompanyCode(String selskapsKode) {
        // Apply conditional logic for 'segment'
        if ("05".equals(selskapsKode)) {
            selskapsKode = "3900";
        } else if ("06".equals(selskapsKode)) {
            selskapsKode = "3963"; // Explicitly set segment to null
        }
        return selskapsKode;
    }

    public List<Object> getProcessedWorklistItemsByTypeSegmentSelskapsKodeAndLukket(
            String type,
            String segment,
            String selskapsKode,
            Integer lukket) {

        selskapsKode = getCompanyCode(selskapsKode);

        return lokau2WorkListRepository.findByTSSL(
                type, segment, selskapsKode, lukket)
                .stream()
                .map(entity -> new WorkListResponse(
                        extractAvtalenr(entity.getBeskrivelse()),
                        entity.getRegnr(),
                        entity.getEierFdato(),
                        entity.getPolicyHolderId(),
                        entity.getSelskapsKode(),
                        entity.getInnkommet(),
                        entity.getType(),
                        entity.getSegment()))
                .collect(Collectors.toList());
    }

    /**
     * Update the 'lukket' field of a worklist item.
     *
     * @param type           the type of the worklist item
     * @param selskapsKode   the selskapsKode of the worklist item
     * @param policyHolderId the policyHolderId of the worklist item
     * @param regnr          the regnr of the worklist item
     * @return true if the update was successful, false otherwise
     */
    @Transactional
    public boolean updateLukket(String type, String selskapsKode, String policyHolderId, String regnr) {

        selskapsKode = getCompanyCode(selskapsKode);

        Optional<Lokau2WorkList> worklistItem = lokau2WorkListRepository
                .findByTypeAndSelskapsKodeAndPolicyHolderIdAndRegnr(
                        type, selskapsKode, policyHolderId, regnr);

        if (worklistItem.isPresent()) {
            Lokau2WorkList item = worklistItem.get();
            item.setLukket(1); // Updating 'lukket' field to 1
            lokau2WorkListRepository.save(item);
            return true;
        }
        return false;
    }

    /**
     * Delete a worklist item by its primary key.
     *
     * @param id the ID of the worklist item to delete
     */
    public void deleteWorklistItem(String id) {
        lokau2WorkListRepository.deleteById(id);
    }
}
