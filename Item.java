public abstract class Item
{
    private String id;
    private String name;
    private String category;
    private String type;
    private String location;
    private String date;
    private String description;

    public Item(String id, String name, String category,
                String type, String location, String date,
                String description)
    {
        this.id = id;
        this.name = name;
        this.category = category;
        this.type = type;
        this.location = location;
        this.date = date;
        this.description = description;
    }

    public String getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getCategory()
    {
        return category;
    }

    public String getType()
    {
        return type;
    }

    public String getLocation()
    {
        return location;
    }

    public String getDate()
    {
        return date;
    }

    public String getDescription()
    {
        return description;
    }

    public abstract String getItemStatus();
}
