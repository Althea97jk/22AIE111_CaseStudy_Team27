package javacase;
  class Resources {
    String resourceId;
    String title;
    String uploadedBy;

    Resources(String resourceId, String title, String uploadedBy) {
        this.resourceId = resourceId;
        this.title = title;
        this.uploadedBy = uploadedBy;
    }

    void download() {
        System.out.println("[Resource] Downloading: " + title + " (ID: " + resourceId + " | By: " + uploadedBy + ")");
    }

    void delete() {
        System.out.println("[Resource] Deleted: " + title);
    }
}