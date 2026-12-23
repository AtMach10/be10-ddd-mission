package com.back.boundedContext.member.in;

import com.back.boundedContext.member.app.facade.MemberFacade;
import com.back.shared.post.dto.PostCommentDto;
import com.back.shared.post.dto.PostDto;
import com.back.shared.post.event.post.PostCommentCreatedEvent;
import com.back.shared.post.event.post.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

@Component
@RequiredArgsConstructor
public class MemberEventListener {

    private final MemberFacade memberFacade;

    //글작성
    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation  = REQUIRES_NEW)
    public void handle(PostCreatedEvent postCreatedEvent) {
        PostDto postDto = postCreatedEvent.getPost();

        memberFacade.findById(postDto.getAuthorId()).ifPresent(member -> {
            member.increaseActivityScore(3);
        });
    }

    //댓글 작성
    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation  = REQUIRES_NEW)
    public void handle(PostCommentCreatedEvent postCommentCreatedEvent) {
        PostCommentDto postCommentDto = postCommentCreatedEvent.getPostcomment();

        memberFacade.findById(postCommentDto.getAuthorId()).ifPresent(member -> {
            member.increaseActivityScore(1);
        });
    }

}
