package com.example.myapplication;

 public class ViewPagerAdapter extends FragmentStateAdapter {
    private final List<Fragment> fragmentList = new ArrayList<>();

    public ViewPagerAdapter(@NonNull FragmentActivity fa) {
        super(fa);
        fragmentList.add(new ArtistsFragment());
        fragmentList.add(new AlbumsFragment());
        fragmentList.add(new SongsFragment());
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return fragmentList.get(position);
    }

    @Override
    public int getItemCount() {
        return fragmentList.size();
    }
}
{
}
