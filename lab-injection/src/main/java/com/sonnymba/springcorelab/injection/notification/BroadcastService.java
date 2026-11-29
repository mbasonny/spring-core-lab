package com.sonnymba.springcorelab.injection.notification;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

/** Injecting a List<Notifier> collects every implementation: no ambiguity at all. */
@Service
public class BroadcastService {

    private final List<Notifier> notifiers;

    public BroadcastService(List<Notifier> notifiers) {
        this.notifiers = List.copyOf(notifiers);
    }

    public List<String> broadcast(String customer, String message) {
        return notifiers.stream().map(n -> n.send(customer, message)).collect(Collectors.toList());
    }

    public List<Notifier> getNotifiers() {
        return notifiers;
    }
}
