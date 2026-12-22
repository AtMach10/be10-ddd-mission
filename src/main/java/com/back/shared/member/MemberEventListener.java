package com.back.shared.member;

import com.back.boundedContext.member.service.MemberService;
import com.back.shared.post.dto.PostCommentDto;
import com.back.shared.post.dto.PostDto;
import com.back.shared.post.event.PostCommentCreatedEvent;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MemberEventListener {

    private final MemberService memberService;

    //글작성
    @EventListener
    public void handle(PostCreatedEvent postCreatedEvent) {
        PostDto postDto = postCreatedEvent.getPost();

        memberService.findById(postDto.getAuthorId()).ifPresent(member -> {
            member.increaseActivityScore(3);
        });
    }

    //댓글 작성
    @EventListener
    public void handle(PostCommentCreatedEvent postCommentCreatedEvent) {
        PostCommentDto postCommentDto = postCommentCreatedEvent.getPostcomment();

        memberService.findById(postCommentDto.getAuthorId()).ifPresent(member -> {
            member.increaseActivityScore(1);
        });
    }

}
