public class FoundItem extends Item
{
    public FoundItem(String id, String name, String category,
                     String location, String date, String description)
    {
        super(id, name, category, "Found",
              location, date, description);
    }

    @Override
    public String getItemStatus()
    {
        return "Found Item";
    }
}
