package com.example.app_pi.Controller;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.app_pi.Model.Article;
import com.example.app_pi.R;

import java.util.List;

public class ArticleAdapter extends BaseAdapter {

    private Context context;
    private List<Article> articles;
    private LayoutInflater inflater;

    public ArticleAdapter(Context context, List<Article> articles) {
        this.context = context;
        this.articles = articles;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return articles.size();
    }

    @Override
    public Object getItem(int position) {
        return articles.get(position);
    }

    @Override
    public long getItemId(int position) {
        return articles.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_article, parent, false);
            holder = new ViewHolder();
            holder.tvTitle = convertView.findViewById(R.id.tvArticleTitle);
            holder.tvContent = convertView.findViewById(R.id.tvArticleContent);
            holder.tvDate = convertView.findViewById(R.id.tvArticleDate);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Article article = articles.get(position);
        holder.tvTitle.setText(article.getTitle());
        holder.tvContent.setText(article.getContent());
        holder.tvDate.setText(article.getDate());

        return convertView;
    }

    static class ViewHolder {
        TextView tvTitle;
        TextView tvContent;
        TextView tvDate;
    }
}