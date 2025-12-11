public static class Builder {
        private Project project;
        
        public Builder(String name, String type) {
            project = new Project();
            project.name = name;
            project.type = type;
        }
        
        public Builder addStep(ProjectStep step) {
            project.steps.add(step);
            return this;
        }
        
        public Builder addParticipant(Participant participant) {
            project.participants.add(participant);
            return this;
        }
        
        public Builder addContent(Content content) {
            project.contents.add(content);
            return this;
        }
        
        public Builder addParticipants(List<Participant> participants) {
            project.participants.addAll(participants);
            return this;
        }
        
        public Builder addContents(List<Content> contents) {
            project.contents.addAll(contents);
            return this;
        }
        
        public Project build() {
            System.out.println("Built project: " + project.name);
            return project;
        }
    }