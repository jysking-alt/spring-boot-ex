package com.example.demo.event;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    // 1. 이벤트 전체 목록 조회 API (Nuxt 리스트 화면 연동)
    @GetMapping
    public ResponseEntity<List<EventResponseDto>> getAllEvents() {
        List<EventResponseDto> events = List.of(
                new EventResponseDto(1L, "오픈 기념 100% 당첨 이벤트", "신규 가입하고 경품 받아가세요!", null, "2026-07-01", "2026-07-31", true, ""),
                new EventResponseDto(2L, "여름 한정 예약 할인 쿠폰", "선착순 500명에게 제공되는 특가 찬스", null, "2026-07-02", "2026-08-15", true, "")
        );
        return ResponseEntity.ok(events);
    }

    // 2. 이벤트 상세조회 API (Nuxt [id].vue 화면 연동)
    @GetMapping("/{id}")
    public ResponseEntity<EventResponseDto> getEventDetail(@PathVariable Long id) {
        // 실제로는 repository.findById(id) 등으로 DB에서 가져옵니다.
        EventResponseDto eventDetail = new EventResponseDto(
                id,
                "오픈 기념 100% 당첨 이벤트 (" + id + "번)",
                "신규 가입하고 경품 받아가세요!",
                "<p>안녕하세요. MEGA SITE입니다. <strong>오픈 기념 이벤트</strong>의 상세 본문 내용입니다. 많은 참여 바랍니다!</p>",
                "2026-07-01",
                "2026-07-31",
                true,
                ""
        );
        return ResponseEntity.ok(eventDetail);
    }
}
