package com.back.boundedContext.post.app.useCase;

import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.PostRepository;
import com.back.global.eventPublisher.EventPublisher;
import com.back.global.rsData.RsData;
import com.back.shared.member.out.MemberApiClient;
import com.back.shared.post.dto.PostDto;
import com.back.shared.post.event.post.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostWriteUseCase {
    private final PostRepository postRepository;
    private final EventPublisher eventPublisher;
    private final MemberApiClient memberApiClient;

    public RsData<Post> write(PostMember author, String title, String content) {
        //글 작성
        Post post = postRepository.save(new Post(author, title, content));

        //이벤트 발행
        eventPublisher.publish(
                new PostCreatedEvent(
                        new PostDto(post)
                )
        );
        String randomSecureTip = memberApiClient.getRandomSecureTip();

        return new RsData<>(
                "200-1",
                "%d번 글이 작성되었습니다. 보안 팁 : 비밀번호의 유효기간은 %s일 입니다."
                        .formatted(post.getId(), randomSecureTip),
                post
        );
    }

}
