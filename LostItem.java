public class LostItem extends Item
{
    public LostItem(String id, String name, String category,
                    String location, String date, String description)
    {
        super(id, name, category, "Lost",
              location, date, description);
    }

    @Override
    public String getItemStatus()
    {
        return "Lost Item";
    }
}
