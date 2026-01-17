package com.fivontwov.service;

import com.fivontwov.dto.AddCommentRequest;
import com.fivontwov.dto.VoteRequest;
import com.fivontwov.model.Comment;
import com.fivontwov.model.Topic;
import com.fivontwov.model.TopicVote;
import com.fivontwov.repo.CommentRepository;
import com.fivontwov.repo.TopicRepository;
import com.fivontwov.repo.TopicVoteRepository;
// import com.fivontwov.grpc.UserGrpcClient; // gRPC disabled
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TopicService {

    private final TopicRepository topicRepository;
    private final CommentRepository commentRepository;
    private final TopicVoteRepository voteRepository;
    // private final UserGrpcClient userClient; // gRPC disabled

    public Topic createTopic(Long userId, String title, String body) {
        // gRPC user verification disabled - skipping user existence check
        Topic t = new Topic();
        t.setUserId(userId);
        t.setTitle(title);
        t.setBody(body);
        return topicRepository.save(t);
    }

    public Comment addComment(Long topicId, AddCommentRequest req) {
        Optional<Topic> topic = topicRepository.findById(topicId);
        if (topic.isEmpty()) throw new IllegalArgumentException("Topic not found");
        // gRPC user verification disabled
        Comment c = new Comment();
        c.setTopicId(topicId);
        c.setParentCommentId(req.getParentCommentId());
        c.setUserId(req.getUserId());
        c.setBody(req.getBody());
        return commentRepository.save(c);
    }

    @Transactional
    public void vote(Long topicId, VoteRequest req) {
        // gRPC user verification disabled
        if (req.getValue() == null || (req.getValue() != 1 && req.getValue() != -1)) throw new IllegalArgumentException("Invalid vote value");
        Optional<Topic> t = topicRepository.findById(topicId);
        if (t.isEmpty()) throw new IllegalArgumentException("Topic not found");

        Optional<TopicVote> existing = voteRepository.findByUserIdAndTopicId(req.getUserId(), topicId);
        if (existing.isPresent()) {
            TopicVote ev = existing.get();
            if (ev.getValue().equals(req.getValue())) {
                // same vote, no-op (or we could remove)
                return;
            }
            ev.setValue(req.getValue());
            voteRepository.save(ev);
        } else {
            TopicVote v = new TopicVote();
            v.setTopicId(topicId);
            v.setUserId(req.getUserId());
            v.setValue(req.getValue());
            voteRepository.save(v);
        }
    }
}
