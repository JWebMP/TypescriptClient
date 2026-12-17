package com.jwebmp.core.base.angular.client.services;

import com.jwebmp.core.base.angular.client.services.interfaces.IComponent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import com.jwebmp.core.base.ajax.AjaxCall;
import com.jwebmp.core.base.ajax.AjaxResponse;
import com.jwebmp.core.base.angular.client.DynamicData;
import com.jwebmp.core.base.angular.client.annotations.angular.NgDataService;
import com.jwebmp.core.base.angular.client.services.interfaces.INgDataService;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

class TasksReconnectTest {
    @NgDataService(value = "all-tasks", listenerName = "all-tasks", fetchOnReconnect = true)
    public static class TasksService implements INgDataService<TasksService> {
        public DynamicData getData(AjaxCall<?> call, AjaxResponse<?> response) {
            return null;
        }
    }

    @Test
    void recoveryIsBoundToTheLifetimeOfTheTaskListener(@TempDir Path root) throws Exception {
        var directory = IComponent.getCurrentAppFile();
        var previous = directory.get();
        try {
            directory.set(root.toFile());
            var ts = new TasksService().renderClassTs().toString();
            int listener = ts.indexOf("this.subscription = this.dataListener.subscribe");
            int recovery = ts.indexOf("this.subscription?.add(this.eventBusService.subscriptionsRestored().subscribe(() => this.fetchData()))");
            assertTrue(listener >= 0 && recovery > listener, ts);
            assertTrue(ts.contains("this.subscription.unsubscribe()"), ts);
        } finally {
            directory.set(previous);
        }
    }
}
