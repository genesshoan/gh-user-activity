package dev.genesshoan.useractivity;

class Event {
  private String id;
  private String type;
  private Actor actor;
  private Repo repo;
  private boolean _public;
  private String created_at;

  public String getId() {
    return id;
  }

  public String getType() {
    return type;
  }

  public Actor getActor() {
    return actor;
  }

  public Repo getRepo() {
    return repo;
  }

  public boolean is_public() {
    return _public;
  }

  public String getCreated_at() {
    return created_at;
  }

  @Override
  public String toString() {
    return switch (type) {
      case "PushEvent" -> " - Pushed commits to " + repo.getName();
      case "IssuesEvent" -> " -  Opened a new issue in " + repo.getName();
      case "WatchEvent" -> " - Starred " + repo.getName();
      default -> " - " + type + " in " + repo.getName();
    };
  }
}
