package com.example;

public class LiveLock {

    static class Worker {
        private String name;
        private boolean isWorking;

        public Worker(String name) {
            this.name = name;
            this.isWorking = true;
        }

        public String getName() {
            return name;
        }

        public boolean isWorking() {
            return isWorking;
        }

        public void work(SharedResource resource, Worker other) {
            while (isWorking) {
                // Если ресурс захвачен другим — уступаем
                if (resource.getOwner() != this) {
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    continue;
                }

                // Если другой все еще работает — уступаем ему
                if (other.isWorking()) {
                    System.out.println(name + ": уступаю " + other.getName());
                    resource.setOwner(other);
                    continue;
                }

                // Работаем!
                System.out.println(name + ": начинаю работать!");
                isWorking = false;
                resource.setOwner(null);
            }
        }
    }

    static class SharedResource {
        private Worker owner;

        public SharedResource(Worker d) {
            this.owner = d;
        }

        public Worker getOwner() {
            return owner;
        }

        public void setOwner(Worker owner) {
            this.owner = owner;
        }
    }

    public static void main(String[] args) {
        final Worker worker1 = new Worker("Worker1");
        final Worker worker2 = new Worker("Worker2");

        final SharedResource resource = new SharedResource(worker1);

        Thread t1 = new Thread(() -> worker1.work(resource, worker2));
        Thread t2 = new Thread(() -> worker2.work(resource, worker1));

        t1.start();
        t2.start();
    }
}
