//package five.ashishkr.journal.controller;
//
//import five.ashishkr.journal.entity.JournalEntry;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/_journal")
//public class JournalEntryController {
//    private final Map<Long, JournalEntry> entries = new HashMap<>();
//
//    /* CREATE */
//    @PostMapping
//    public String createEntries(@RequestBody JournalEntry entries) {
//        this.entries.put(entries.getId(), entries);
//        return "Data Added!";
//    }
//
//    /* READ */
//    @GetMapping
//    public List<JournalEntry> getAll() {
//        return new ArrayList<>(entries.values());
//    }
//
//    /* READ MY ID */
//    @GetMapping("/id/{myId}")
//    public JournalEntry getById(@PathVariable Long myId) {
//        return entries.get(myId);
//    }
//
//    /* UPDATE */
//    @PutMapping()
//    public String updateEntry(@RequestBody JournalEntry entries) {
//        this.entries.put(entries.getId(), entries);
//        return "Data Entry Updated Successfully";
//    }
//
//    /* DELETE */
//    @DeleteMapping("/id/{myId}")
//    public String deleteById(@PathVariable Long myId) {
//        entries.remove(myId);
//        return "Entry referenced to id=" + myId + " has been deleted";
//    }
//}
